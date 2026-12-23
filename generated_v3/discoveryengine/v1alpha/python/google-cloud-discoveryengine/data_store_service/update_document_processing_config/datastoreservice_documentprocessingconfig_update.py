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

# [START discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.DataStoreServiceClient()


def update_document_processing_config(
    project_id: str, location_id: str, data_store_id: str
) -> None:
    """Updates the document processing configuration for a data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID of the DataStore (for example, 'global', 'us', 'eu').
        data_store_id: The unique identifier of the DataStore.
    """
    config_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/default_collection/dataStores/{data_store_id}/"
        f"documentProcessingConfig"
    )

    parsing_config = (
        discoveryengine_v1alpha.DocumentProcessingConfig.ParsingConfig(
            digital_parsing_config=discoveryengine_v1alpha.DocumentProcessingConfig.ParsingConfig.DigitalParsingConfig()
        )
    )

    document_processing_config = (
        discoveryengine_v1alpha.DocumentProcessingConfig(
            name=config_name,
            default_parsing_config=parsing_config,
        )
    )

    request = discoveryengine_v1alpha.UpdateDocumentProcessingConfigRequest(
        document_processing_config=document_processing_config,
    )

    try:
        response = client.update_document_processing_config(request=request)
        print(f"Updated document processing config: {response.name}")
    except google.api_core.exceptions.GoogleAPIError as error:
        print(
            f"error: failed to update document processing config for "
            f"project_id={project_id} location_id={location_id} "
            f"data_store_id={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_update]