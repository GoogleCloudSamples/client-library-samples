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

# [START discoveryengine_v1_identitymappingstoreservice_identitymappingstore_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.IdentityMappingStoreServiceClient()


def delete_identity_mapping_store(
    project_id: str, location_id: str, identity_mapping_store_id: str
) -> None:
    """Deletes an identity mapping store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the store exists (for example, 'global').
        identity_mapping_store_id: The ID of the identity mapping store to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/identityMappingStores/{identity_mapping_store_id}"

    request = discoveryengine_v1.DeleteIdentityMappingStoreRequest(
        name=name,
    )

    operation = None
    try:
        operation = client.delete_identity_mapping_store(request=request)
        operation.result()
        print(f"Deleted identity mapping store: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        if (
            operation is not None
            and operation.operation.done
            and not getattr(operation.operation.error, "code", 0)
            and "neither response nor error set" in str(error)
        ):
            print(f"Deleted identity mapping store: {name}")
        else:
            print(
                f"error: failed to delete identity mapping store {identity_mapping_store_id} "
                f"in project {project_id}, location {location_id}: {error}",
                file=sys.stderr,
            )
            raise
# [END discoveryengine_v1_identitymappingstoreservice_identitymappingstore_delete]