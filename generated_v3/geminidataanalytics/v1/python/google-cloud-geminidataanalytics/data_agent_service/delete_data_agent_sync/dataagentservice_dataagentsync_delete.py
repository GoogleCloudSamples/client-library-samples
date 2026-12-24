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

# [START geminidataanalytics_v1_dataagentservice_dataagentsync_delete]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1

client = geminidataanalytics_v1.DataAgentServiceClient()


def delete_data_agent_sync(project_id: str, location_id: str, data_agent_id: str) -> None:
    """Delete a DataAgent synchronously.

    Args:
        project_id: The Google Cloud project ID containing the DataAgent.
        location_id: The Google Cloud location where the DataAgent is located (for
          example, 'global').
        data_agent_id: The ID of the DataAgent to delete. Must match
          '^[a-z]([a-z0-9-]{0,61}[a-z0-9])?$'.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataAgents/{data_agent_id}"

    request = geminidataanalytics_v1.DeleteDataAgentRequest(
        name=name,
    )

    try:
        client.delete_data_agent_sync(request=request)
        print(f"DataAgent successfully deleted: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete DataAgent {data_agent_id} in "
            f"projects/{project_id}/locations/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1_dataagentservice_dataagentsync_delete]