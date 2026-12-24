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

# [START dialogflow_v3beta1_versions_version_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_version(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    version_id: str,
) -> None:
    """Updates the specified flow version in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the agent, for example, 'global' or 'us-central1'.
        agent_id: The ID of the Dialogflow CX agent.
        flow_id: The ID of the flow containing the version.
        version_id: The ID of the version to update.
    """
    if location_id == "global":
        client = dialogflowcx_v3beta1.VersionsClient()
    else:
        client = dialogflowcx_v3beta1.VersionsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    version_name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"flows/{flow_id}/versions/{version_id}"
    )

    version = dialogflowcx_v3beta1.Version(
        name=version_name,
        description="Updated flow version description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = dialogflowcx_v3beta1.UpdateVersionRequest(
        version=version,
        update_mask=update_mask,
    )

    try:
        response = client.update_version(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: UpdateVersion failed for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}, "
            f"flow_id={flow_id}, version_id={version_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_versions_version_update]