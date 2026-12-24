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

from nodegroupcontroller_nodegroup_resize import resize_node_group

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

region_id = os.environ.get("REGION_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if region_id:
    region_id = region_id.strip("'\"")
if not region_id:
    region_id = ""

cluster_id = os.environ.get("CLUSTER_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if cluster_id:
    cluster_id = cluster_id.strip("'\"")
if not cluster_id:
    cluster_id = ""

node_group_id = os.environ.get("NODE_GROUP_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if node_group_id:
    node_group_id = node_group_id.strip("'\"")
if not node_group_id:
    node_group_id = ""


if __name__ == "__main__":
    resize_node_group(project_id, region_id, cluster_id, node_group_id)

