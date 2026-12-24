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

# [START discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.DataStoreServiceClient()


def get_document_processing_config(
    location_id: str, data_store_id: str, project_id: str
) -> None:
    """Retrieves the DocumentProcessingConfig for a DataStore.

    Args:
        location_id: The Google Cloud location ID (for example, 'global' or 'us').
        data_store_id: The ID of the DataStore.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/default_collection/dataStores/{data_store_id}"
        "/documentProcessingConfig"
    )

    request = discoveryengine_v1alpha.GetDocumentProcessingConfigRequest(
        name=name,
    )

    try:
        response = client.get_document_processing_config(request=request)
        print(f"Document processing config name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get document processing config for "
            f"project_id={project_id}, location={location_id}, "
            f"data_store_id={data_store_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_get]