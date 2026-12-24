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

# [START discoveryengine_v1_identitymappingstoreservice_import_identity_mappings]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.IdentityMappingStoreServiceClient()


def import_identity_mappings(
    project_id: str, location_id: str, identity_mapping_store_id: str
) -> None:
    """Imports identity mappings into an Identity Mapping Store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        identity_mapping_store_id: The identifier of the target Identity Mapping Store.
    """
    identity_mapping_store = (
        f"projects/{project_id}/locations/{location_id}/"
        f"identityMappingStores/{identity_mapping_store_id}"
    )

    inline_source = discoveryengine_v1.ImportIdentityMappingsRequest.InlineSource(
        identity_mapping_entries=[
            discoveryengine_v1.IdentityMappingEntry(
                external_identity="example-external-user-id",
                user_id="example-user-id",
            )
        ]
    )

    request = discoveryengine_v1.ImportIdentityMappingsRequest(
        identity_mapping_store=identity_mapping_store,
        inline_source=inline_source,
    )

    try:
        operation = client.import_identity_mappings(request=request)
        response = operation.result()
        print(f"Import identity mappings operation finished: {response}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: import_identity_mappings failed for project={project_id} "
            f"location={location_id} store={identity_mapping_store_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_identitymappingstoreservice_import_identity_mappings]