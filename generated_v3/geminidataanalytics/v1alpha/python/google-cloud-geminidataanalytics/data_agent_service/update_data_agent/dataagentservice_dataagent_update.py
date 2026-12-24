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

# [START geminidataanalytics_v1alpha_dataagentservice_dataagent_update]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1alpha
from google.protobuf import field_mask_pb2

client = geminidataanalytics_v1alpha.DataAgentServiceClient()


def update_data_agent(project_id: str, location_id: str, data_agent_id: str) -> None:
    """Updates a DataAgent resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        data_agent_id: The resource ID of the DataAgent.
    """
    data_agent = geminidataanalytics_v1alpha.DataAgent(
        name=f"projects/{project_id}/locations/{location_id}/dataAgents/{data_agent_id}",
        description="Updated data agent description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_data_agent(
            data_agent=data_agent,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated DataAgent: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateDataAgent request failed for agent {data_agent_id} in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END geminidataanalytics_v1alpha_dataagentservice_dataagent_update]