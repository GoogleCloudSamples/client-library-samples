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

# [START discoveryengine_v1beta_engineservice_engine_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta


def create_engine(
    project_id: str, location_id: str, collection_id: str, engine_id: str
) -> None:
    """Creates an engine in Google Cloud Discovery Engine.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud region or multi-region where the service
            is located (for example, 'global' or 'us-central1').
        collection_id: The ID of the Collection (for example,
            'default_collection').
        engine_id: The ID to use for the Engine, which becomes the final
            component of the Engine resource name.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-discoveryengine.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1beta.EngineServiceClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"
    )

    # Search engines require at least one pre-existing data store attached upon creation.
    engine = discoveryengine_v1beta.Engine(
        display_name="Sample Search Engine",
        solution_type=discoveryengine_v1beta.SolutionType.SOLUTION_TYPE_SEARCH,
        search_engine_config=discoveryengine_v1beta.Engine.SearchEngineConfig(
            search_tier=discoveryengine_v1beta.SearchTier.SEARCH_TIER_STANDARD,
        ),
        data_store_ids=["example-data-store-id"],
    )

    request = discoveryengine_v1beta.CreateEngineRequest(
        parent=parent,
        engine=engine,
        engine_id=engine_id,
    )

    try:
        operation = client.create_engine(request=request)
        response = operation.result()
        print(f"Created engine: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create engine {engine_id} in {parent}: {exc.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_engineservice_engine_create]