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

# [START discoveryengine_v1alpha_engineservice_engine_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha


def create_engine(
    project_id: str, location_id: str, collection_id: str, engine_id: str
) -> None:
    """Creates a search engine in a collection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location ID (for example, 'global').
        collection_id: The ID of the Collection (for example, 'default_collection').
        engine_id: The caller-chosen ID to use for the Engine.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-discoveryengine.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1alpha.EngineServiceClient(
        client_options=client_options
    )

    parent = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"

    engine = discoveryengine_v1alpha.Engine(
        display_name="Sample Search Engine",
        solution_type=discoveryengine_v1alpha.SolutionType.SOLUTION_TYPE_SEARCH,
        search_engine_config=discoveryengine_v1alpha.Engine.SearchEngineConfig(
            search_tier=discoveryengine_v1alpha.SearchTier.SEARCH_TIER_STANDARD
        ),
        data_store_ids=["example-data-store-id"],
    )

    try:
        operation = client.create_engine(
            parent=parent,
            engine=engine,
            engine_id=engine_id,
        )
        print("Waiting for engine creation to complete...")
        response = operation.result()
        print(f"Created engine: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_engine failed for project_id={project_id}, "
            f"location_id={location_id}, collection_id={collection_id}, "
            f"engine_id={engine_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_engineservice_engine_create]