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

# [START discoveryengine_v1alpha_documentservice_purge_documents]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.DocumentServiceClient()


def purge_documents(
    project_id: str, location_id: str, data_store_id: str, branch_id: str
) -> None:
    """Use the purge_documents method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1')
        data_store_id: ID of the DataStore (for example, 'example-datastore-id')
        branch_id: ID of the Branch (for example, 'example-branch-id')
    """
    filter = "*"
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/branches/{branch_id}"
    )

    request = discoveryengine_v1alpha.PurgeDocumentsRequest(
        parent=parent,
        filter=filter,
    )

    try:
        operation = client.purge_documents(request=request)
        response = operation.result()
        print(f"Purge completed. Documents purged: {response.purge_count}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to purge documents for project_id={project_id} "
            f"location_id={location_id} data_store_id={data_store_id} "
            f"branch_id={branch_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_documentservice_purge_documents]