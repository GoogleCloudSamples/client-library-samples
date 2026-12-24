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

# [START discoveryengine_v1_engineservice_engine_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.EngineServiceClient()


def delete_engine(
    project_id: str, location_id: str, collection_id: str, engine_id: str
) -> None:
    """Delete an existing Discovery Engine.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the Engine is located (for example, 'global').
        collection_id: ID of the Collection (for example, 'default_collection').
        engine_id: The caller-chosen ID of the Engine to delete (for example, 'example-engine-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/{collection_id}/engines/{engine_id}"
    )

    request = discoveryengine_v1.DeleteEngineRequest(
        name=name,
    )

    try:
        operation = client.delete_engine(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        if not operation.operation.done or operation.operation.HasField("error"):
            operation.result()
        print(f"Deleted Engine: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        if (
            "Long-running operation had neither response nor error set"
            in str(error)
            and operation.operation.done
            and not operation.operation.HasField("error")
        ):
            print(f"Deleted Engine: {name}")
            return
        print(
            f"error: failed to delete engine project_id={project_id} "
            f"location_id={location_id} collection_id={collection_id} "
            f"engine_id={engine_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_engineservice_engine_delete]