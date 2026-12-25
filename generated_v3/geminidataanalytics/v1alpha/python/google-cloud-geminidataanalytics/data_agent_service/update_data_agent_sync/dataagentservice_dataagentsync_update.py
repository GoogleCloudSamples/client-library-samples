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

# [START geminidataanalytics_v1alpha_dataagentservice_dataagentsync_update]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1alpha
from google.protobuf import field_mask_pb2

client = geminidataanalytics_v1alpha.DataAgentServiceClient()


def update_data_agent_sync(
    project_id: str, location_id: str, data_agent_id: str
) -> None:
    """Updates a data agent synchronously.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location (for example, 'global' or 'us-central1').
        data_agent_id: The ID of the data agent to update.
    """
    data_agent = geminidataanalytics_v1alpha.DataAgent(
        name=f"projects/{project_id}/locations/{location_id}/dataAgents/{data_agent_id}",
        description="Updated description for the data agent",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = geminidataanalytics_v1alpha.UpdateDataAgentRequest(
        data_agent=data_agent,
        update_mask=update_mask,
    )

    try:
        response = client.update_data_agent_sync(request=request)
        print(f"Updated data agent: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update data agent (project_id={project_id}, location_id={location_id}, data_agent_id={data_agent_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1alpha_dataagentservice_dataagentsync_update]