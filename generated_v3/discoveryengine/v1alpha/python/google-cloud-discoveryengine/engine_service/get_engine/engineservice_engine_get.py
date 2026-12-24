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

# [START discoveryengine_v1alpha_engineservice_engine_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.EngineServiceClient()


def get_engine(
    project_id: str, location_id: str, collection_id: str, engine_id: str
) -> None:
    """Retrieves an existing Discovery Engine engine.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        collection_id: ID of the collection (for example, 'default_collection').
        engine_id: Caller-chosen ID of the engine. Must be 1-63 characters and match /[a-z0-9][a-z0-9-_]*/.
    """
    name = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}/engines/{engine_id}"

    request = discoveryengine_v1alpha.GetEngineRequest(name=name)

    try:
        response = client.get_engine(request=request)
        print(f"Retrieved engine: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve engine {engine_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_engineservice_engine_get]