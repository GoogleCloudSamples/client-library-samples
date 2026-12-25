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

# [START discoveryengine_v1beta_assistantservice_assistant_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.AssistantServiceClient()


def get_assistant(
    project_id: str,
    location_id: str,
    collection_id: str,
    engine_id: str,
    assistant_id: str,
) -> None:
    """Retrieves a Discovery Engine Assistant.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location ID (for example, 'global').
        collection_id: ID of the Collection (for example, 'default_collection').
        engine_id: ID of the Engine (for example, 'example-engine-id').
        assistant_id: ID of the Assistant (for example, 'example-assistant-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}/engines/{engine_id}/assistants/{assistant_id}"
    )

    request = discoveryengine_v1beta.GetAssistantRequest(
        name=name,
    )

    try:
        response = client.get_assistant(request=request)
        print(f"Retrieved assistant: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve assistant "
            f"(project_id={project_id}, location_id={location_id}, "
            f"collection_id={collection_id}, engine_id={engine_id}, "
            f"assistant_id={assistant_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1beta_assistantservice_assistant_get]