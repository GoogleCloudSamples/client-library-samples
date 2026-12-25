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

# [START discoveryengine_v1beta_documentservice_purge_documents]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.DocumentServiceClient()


def purge_documents(
    project_id: str, location_id: str, data_store_id: str, branch_id: str
) -> None:
    """Purges documents from a specified branch in a data store.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'global').
        data_store_id: ID of the DataStore (for example,
          'example-data-store-id').
        branch_id: ID of the Branch (for example, 'default_branch').
    """
    filter = "*"
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/branches/{branch_id}"
    )
    force = True

    request = discoveryengine_v1beta.PurgeDocumentsRequest(
        parent=parent,
        filter=filter,
        force=force,
    )

    try:
        operation = client.purge_documents(request=request)
        response = operation.result()
        print(f"Purged document count: {response.purge_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to purge documents for project={project_id}, "
            f"location={location_id}, data_store={data_store_id}, "
            f"branch={branch_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_documentservice_purge_documents]