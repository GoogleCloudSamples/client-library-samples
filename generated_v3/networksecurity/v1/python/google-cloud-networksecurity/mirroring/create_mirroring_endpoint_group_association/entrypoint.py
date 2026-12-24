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

from mirroring_mirroringendpointgroupassociation_create import create_mirroring_endpoint_group_association

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

location_id = os.environ.get("LOCATION_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

mirroring_endpoint_group_association_id = os.environ.get("MIRRORING_ENDPOINT_GROUP_ASSOCIATION_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if mirroring_endpoint_group_association_id:
    mirroring_endpoint_group_association_id = mirroring_endpoint_group_association_id.strip("'\"")
if not mirroring_endpoint_group_association_id:
    mirroring_endpoint_group_association_id = ""

mirroring_endpoint_group_id = os.environ.get("MIRRORING_ENDPOINT_GROUP_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if mirroring_endpoint_group_id:
    mirroring_endpoint_group_id = mirroring_endpoint_group_id.strip("'\"")
if not mirroring_endpoint_group_id:
    mirroring_endpoint_group_id = ""

network_id = os.environ.get("NETWORK_ID") or (sys.argv[5] if len(sys.argv) > 5 else None)
if network_id:
    network_id = network_id.strip("'\"")
if not network_id:
    network_id = ""


if __name__ == "__main__":
    create_mirroring_endpoint_group_association(project_id, location_id, mirroring_endpoint_group_association_id, mirroring_endpoint_group_id, network_id)

