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

# [START discoveryengine_v1alpha_engineservice_pause_engine]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.EngineServiceClient()


def pause_engine(
    location_id: str, project_id: str, collection_id: str, engine_id: str
) -> None:
    """Pauses a recommendation engine.

    Args:
        location_id: The location ID where the service is located (for example,
          'global', 'us', 'eu').
        project_id: The Google Cloud project ID hosting the Discovery Engine
          resources.
        collection_id: The ID of the collection containing the engine,
          typically 'default_collection'.
        engine_id: The ID of the recommendation engine to pause.
    """
    name = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}/engines/{engine_id}"

    request = discoveryengine_v1alpha.PauseEngineRequest(
        name=name,
    )

    try:
        response = client.pause_engine(request=request)
        print(f"Engine paused: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to pause engine (project_id={project_id}, location_id={location_id}, collection_id={collection_id}, engine_id={engine_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_engineservice_pause_engine]