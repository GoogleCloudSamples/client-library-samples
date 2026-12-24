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

# [START discoveryengine_v1_identitymappingstoreservice_identitymappingstore_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.IdentityMappingStoreServiceClient()


def get_identity_mapping_store(
    project_id: str, location_id: str, identity_mapping_store_id: str
) -> None:
    """Retrieves an Identity Mapping Store resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud location where the service is located (for example, 'global')
        identity_mapping_store_id: The client-defined ID of the Identity Mapping Store (for example, 'example-identity-mapping-store')
    """
    name = f"projects/{project_id}/locations/{location_id}/identityMappingStores/{identity_mapping_store_id}"

    request = discoveryengine_v1.GetIdentityMappingStoreRequest(name=name)

    try:
        response = client.get_identity_mapping_store(request=request)
        print(f"Identity Mapping Store retrieved: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve Identity Mapping Store '{identity_mapping_store_id}' "
            f"in project '{project_id}' at location '{location_id}': {e.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_identitymappingstoreservice_identitymappingstore_get]