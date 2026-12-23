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

# [START monitoring_v3_groupservice_group_update]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3

client = monitoring_v3.GroupServiceClient()


def update_group(project_id: str, group_id: str) -> None:
    """Use the update_group method.

    Args:
        project_id: The Google Cloud project ID.
        group_id: The server-generated ID of the group to update.
    """
    group_name = f"projects/{project_id}/groups/{group_id}"

    try:
        # Retrieve the existing group to preserve its fields during replacement.
        group = client.get_group(name=group_name)
        group.display_name = "updated-group-name"

        response = client.update_group(group=group)
        print(f"Updated group: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the group exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateGroup request failed for group {group_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END monitoring_v3_groupservice_group_update]