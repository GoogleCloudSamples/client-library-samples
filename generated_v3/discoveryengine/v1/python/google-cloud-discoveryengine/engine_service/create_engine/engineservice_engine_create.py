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

# [START discoveryengine_v1_engineservice_engine_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1


def create_engine(
    project_id: str,
    location_id: str,
    collection_id: str,
    engine_id: str,
    data_store_id: str = "example-data-store-id",
) -> None:
    """Creates a search engine within a collection.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the service is hosted (for example, 'global').
        collection_id: The ID of the collection (typically 'default_collection').
        engine_id: Caller-specified ID for the engine conforming to RFC-1034.
        data_store_id: The ID of an existing data store to link to the engine.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-discoveryengine.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1.EngineServiceClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/collections/{collection_id}"

    # Search engine initialization requires linking at least one data store.
    engine = discoveryengine_v1.Engine(
        display_name="Example Search Engine",
        solution_type=discoveryengine_v1.SolutionType.SOLUTION_TYPE_SEARCH,
        search_engine_config=discoveryengine_v1.Engine.SearchEngineConfig(),
        data_store_ids=[data_store_id],
    )

    request = discoveryengine_v1.CreateEngineRequest(
        parent=parent,
        engine=engine,
        engine_id=engine_id,
    )

    try:
        operation = client.create_engine(request=request)
        response = operation.result()
        print(f"Engine ID: {response.name.split('/')[-1]}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Name: {response.name}")
        print(f"Solution Type: {response.solution_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create engine project_id={project_id} "
            f"location_id={location_id} collection_id={collection_id} "
            f"engine_id={engine_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_engineservice_engine_create]