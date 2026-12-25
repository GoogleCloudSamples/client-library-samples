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

from organizationsecurityprofilegroupservice_securityprofilegroup_get import get_security_profile_group

# Support environment variables with optional CLI argument overrides
projects_organization_id = os.environ.get("PROJECTS_ORGANIZATION_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if projects_organization_id:
    projects_organization_id = projects_organization_id.strip("'\"")
if not projects_organization_id:
    projects_organization_id = ""

location_id = os.environ.get("LOCATION_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

security_profile_group_id = os.environ.get("SECURITY_PROFILE_GROUP_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if security_profile_group_id:
    security_profile_group_id = security_profile_group_id.strip("'\"")
if not security_profile_group_id:
    security_profile_group_id = ""


if __name__ == "__main__":
    get_security_profile_group(projects_organization_id, location_id, security_profile_group_id)

