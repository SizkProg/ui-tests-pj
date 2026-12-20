set -eu
adb install wiki.apk
appium --address 127.0.0.1 --log-level warn > appium.log 2>&1 &
server=$!
trap 'kill "$server" || true' EXIT
curl -fsS --retry 15 --retry-delay 2 --retry-connrefused http://127.0.0.1:4723/status
mvn -B -ntp test -Dgroups=mobile
