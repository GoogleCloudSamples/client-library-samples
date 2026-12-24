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

# [START discoveryengine_v1beta_assistantservice_assistant_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.AssistantServiceClient()


def create_assistant(
    assistant_id: str,
    project_id: str,
    location_id: str,
    collection_id: str,
    engine_id: str,
) -> None:
    """Creates an assistant within a specified engine.

    Args:
        assistant_id: The caller-chosen ID for the assistant to create.
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'global').
        collection_id: ID of the collection (for example, 'default_collection').
        engine_id: ID of the engine (for example, 'example-engine-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/engines/{engine_id}"
    )
    assistant = discoveryengine_v1beta.Assistant(
        display_name="Example Assistant",
        description="Example assistant for conversational search.",
    )

    request = discoveryengine_v1beta.CreateAssistantRequest(
        parent=parent,
        assistant=assistant,
        assistant_id=assistant_id,
    )

    try:
        response = client.create_assistant(request=request)
        print(f"Created assistant: {response.name}")
        print(f"Display name: {response.display_name}")
        if response.create_time:
            print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create assistant {assistant_id!r} in "
            f"project {project_id!r}, location {location_id!r}, "
            f"engine {engine_id!r}: {error}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1beta_assistantservice_assistant_create]