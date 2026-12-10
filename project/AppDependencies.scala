
import sbt._

object AppDependencies {

  private val playVersion                 = "-play-30"
  private val bootstrapVersion            = "10.9.0"
  private val domainVersion               = "8.3.0-play-28"
  private val scalaTestVersion            = "3.2.18"
  private val scalaTestPlusPlayVersion    = "7.0.1"
  private val wireMockVersion             = "3.0.1"
  private val hmrcMongoVersion            = "2.12.0"
  private val quartzSchedulerVersion      = "1.3.0-pekko-1.1.x"
  private val flexmarkAllVersion          = "0.64.8"
  private val taxYearVersion              = "6.0.0"
  private val pekkoVersion                = "1.7.1"

  val dependencyOverrides: Seq[ModuleID] = Seq(
    "com.mchange"                % "mchange-commons-java" % "0.6.1",
    "com.mchange"                % "c3p0"                 % "0.14.2"
  )

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"               %%  "tax-year"                        % taxYearVersion,
    "uk.gov.hmrc"               %% s"bootstrap-backend$playVersion"   % bootstrapVersion,
    "uk.gov.hmrc"               %%  "domain"                          % domainVersion,
    "uk.gov.hmrc.mongo"         %% s"hmrc-mongo$playVersion"          % hmrcMongoVersion,
    "io.github.samueleresca"    %% "pekko-quartz-scheduler"           % quartzSchedulerVersion,
    "org.apache.pekko"          %% "pekko-protobuf-v3"                % pekkoVersion,
    "org.apache.pekko"          %% "pekko-serialization-jackson"      % pekkoVersion,
    "org.apache.pekko"          %% "pekko-stream"                     % pekkoVersion,
    "org.apache.pekko"          %% "pekko-actor"                      % pekkoVersion,
    "org.apache.pekko"          %% "pekko-actor-typed"                % pekkoVersion,
    "org.apache.pekko"          %% "pekko-slf4j"                      % pekkoVersion
  ) ++ dependencyOverrides

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"               %% s"bootstrap-test$playVersion"      %  bootstrapVersion,
    "org.scalatest"             %%  "scalatest"                       %  scalaTestVersion,
    "org.scalatestplus.play"    %%  "scalatestplus-play"              %  scalaTestPlusPlayVersion,
    "com.vladsch.flexmark"      %   "flexmark-all"                    %  flexmarkAllVersion,
    "org.scalatestplus"         %%  "mockito-4-5"                     % "3.2.12.0",
    "org.apache.pekko"          %% "pekko-protobuf-v3"                % pekkoVersion,
    "org.apache.pekko"          %% "pekko-serialization-jackson"      % pekkoVersion,
    "org.apache.pekko"          %% "pekko-stream"                     % pekkoVersion,
    "org.apache.pekko"          %% "pekko-actor"                      % pekkoVersion,
    "org.apache.pekko"          %% "pekko-actor-typed"                % pekkoVersion,
    "org.apache.pekko"          %% "pekko-slf4j"                      % pekkoVersion
  ).map(_ % Test)

  val it: Seq[ModuleID] = Seq(
    "com.github.tomakehurst"  %   "wiremock-jre8-standalone"      % wireMockVersion,
    "uk.gov.hmrc.mongo"       %%  s"hmrc-mongo-test$playVersion"  % hmrcMongoVersion
  ).map( _ % Test)


  def apply(): Seq[ModuleID] = compile ++ test
}
