# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

import os
import sys

from sqlconnectservice_connectsettings_resolve import resolve_connect_settings

# Support environment variables with optional CLI argument overrides
location = os.environ.get("LOCATION") or (sys.argv[1] if len(sys.argv) > 1 else None)
if location:
    location = location.strip("'\"")
if not location:
    location = ""

dns_name = os.environ.get("DNS_NAME") or (sys.argv[2] if len(sys.argv) > 2 else None)
if dns_name:
    dns_name = dns_name.strip("'\"")
if not dns_name:
    dns_name = ""


if __name__ == "__main__":
    resolve_connect_settings(location, dns_name)

