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

# [START discoveryengine_v1_engineservice_engine_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1
from google.protobuf import field_mask_pb2

client = discoveryengine_v1.EngineServiceClient()


def update_engine(
    project_id: str, location_id: str, collection_id: str, engine_id: str
) -> None:
    """Updates an existing Engine resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location/region of the engine (for example, 'global',
          'us', or 'eu').
        collection_id: The ID of the Collection containing the Engine.
          Typically 'default_collection'.
        engine_id: The unique identifier of the existing Engine to update.
    """
    engine = discoveryengine_v1.Engine(
        name=f"projects/{project_id}/locations/{location_id}/collections/{collection_id}/engines/{engine_id}",
        display_name="Updated Search Engine",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    request = discoveryengine_v1.UpdateEngineRequest(
        engine=engine,
        update_mask=update_mask,
    )

    try:
        response = client.update_engine(request=request)
        print(f"Updated engine: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update engine project_id={project_id} "
            f"location_id={location_id} collection_id={collection_id} "
            f"engine_id={engine_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_engineservice_engine_update]