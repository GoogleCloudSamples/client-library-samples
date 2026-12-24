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

from gdchardwaremanagement_actiononcomment_record import record_action_on_comment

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

order_id = os.environ.get("ORDER_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if order_id:
    order_id = order_id.strip("'\"")
if not order_id:
    order_id = ""

comment_id = os.environ.get("COMMENT_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if comment_id:
    comment_id = comment_id.strip("'\"")
if not comment_id:
    comment_id = ""


if __name__ == "__main__":
    record_action_on_comment(project_id, location_id, order_id, comment_id)

