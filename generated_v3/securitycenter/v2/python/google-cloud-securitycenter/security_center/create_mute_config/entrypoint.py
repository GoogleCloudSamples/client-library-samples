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

from securitycenter_muteconfig_create import create_mute_config

# Support environment variables with optional CLI argument overrides
organization_id = os.environ.get("ORGANIZATION_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if organization_id:
    organization_id = organization_id.strip("'\"")
if not organization_id:
    organization_id = ""

location_id = os.environ.get("LOCATION_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

mute_config_id = os.environ.get("MUTE_CONFIG_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if mute_config_id:
    mute_config_id = mute_config_id.strip("'\"")
if not mute_config_id:
    mute_config_id = ""


if __name__ == "__main__":
    create_mute_config(organization_id, location_id, mute_config_id)

