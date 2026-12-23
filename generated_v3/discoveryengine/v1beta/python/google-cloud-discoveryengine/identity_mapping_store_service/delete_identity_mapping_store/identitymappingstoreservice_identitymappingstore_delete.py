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

# [START discoveryengine_v1beta_identitymappingstoreservice_identitymappingstore_delete]
import sys
import time

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.IdentityMappingStoreServiceClient()


def delete_identity_mapping_store(
    project_id: str, location_id: str, identity_mapping_store_id: str
) -> None:
    """Use the delete_identity_mapping_store method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        identity_mapping_store_id: Caller-chosen ID of the existing Identity Mapping Store to delete. Must contain only letters, numbers, underscores, and hyphens (up to 63 characters).
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/identityMappingStores/"
        f"{identity_mapping_store_id}"
    )

    try:
        operation = client.delete_identity_mapping_store(name=name)
        while not operation.done():
            time.sleep(1)
        if operation.operation.HasField("error") or operation.operation.HasField(
            "response"
        ):
            operation.result()
        print(f"Deleted Identity Mapping Store: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete Identity Mapping Store {identity_mapping_store_id} "
            f"in project {project_id} location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_identitymappingstoreservice_identitymappingstore_delete]