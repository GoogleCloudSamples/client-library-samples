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

# [START monitoring_v3_groupservice_group_delete]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3

client = monitoring_v3.GroupServiceClient()


def delete_group(group_id: str, project_id: str) -> None:
    """Deletes a Cloud Monitoring group.

    Args:
        group_id: Server-generated ID of the Monitoring group to delete (for
          example, '123456789').
        project_id: The Google Cloud project ID where the group is located.
    """
    name = f"projects/{project_id}/groups/{group_id}"

    try:
        client.delete_group(name=name)
        print(f"Deleted group: {name}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: group {group_id} not found in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete group {group_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END monitoring_v3_groupservice_group_delete]