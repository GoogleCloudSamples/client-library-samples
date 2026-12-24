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

# [START ces_v1beta_agentservice_generate_app_resource]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def generate_app_resource(project_id: str, location_id: str, app_id: str) -> None:
    """Generates an app resource using AgentService.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud multi-region location for the CES app (for example, 'us' or 'eu').
        app_id: The ID of the CES app to generate the resource for.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    agent = ces_v1beta.Agent(
        display_name="example-agent",
        description="A customer support agent that answers product questions.",
        instruction="Greet the user and answer questions about products.",
        llm_agent=ces_v1beta.Agent.LlmAgent(),
    )
    app_generation_config = (
        ces_v1beta.GenerateAppResourceRequest.AppGenerationConfig(
            context="Generate a helpful customer support agent that answers product questions.",
        )
    )

    request = ces_v1beta.GenerateAppResourceRequest(
        parent=parent,
        agent=agent,
        app_generation_config=app_generation_config,
    )

    try:
        operation = client.generate_app_resource(request=request)
        print("Waiting for operation to complete...")
        response = operation.result()
        print(f"Generated app resource: {response}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: generate_app_resource failed (project_id={project_id}, location_id={location_id}, app_id={app_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_generate_app_resource]