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

# [START ces_v1_agentservice_agent_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1
from google.protobuf import field_mask_pb2

client = ces_v1.AgentServiceClient()


def update_agent(
    project_id: str, location_id: str, app_id: str, agent_id: str
) -> None:
    """Updates an agent in a Customer Engagement Suite application.

    Args:
        project_id: The Google Cloud project ID containing the target CES app.
        location_id: The Google Cloud region where the CES app is provisioned.
        app_id: The ID of the existing CES application parent resource.
        agent_id: The ID of the existing agent to update.
    """
    agent = ces_v1.Agent(
        name=f"projects/{project_id}/locations/{location_id}/apps/{app_id}/agents/{agent_id}",
        description="Updated description for customer service agent",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_agent(
            agent=agent,
            update_mask=update_mask,
        )
        print(f"Updated agent: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update agent {agent_id} in app {app_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_agent_update]