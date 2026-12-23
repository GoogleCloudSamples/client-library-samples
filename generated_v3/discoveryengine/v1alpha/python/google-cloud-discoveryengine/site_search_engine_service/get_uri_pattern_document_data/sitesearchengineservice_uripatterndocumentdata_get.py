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

# [START discoveryengine_v1alpha_sitesearchengineservice_uripatterndocumentdata_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SiteSearchEngineServiceClient()


def get_uri_pattern_document_data(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_store_id: str,
) -> None:
    """Gets URI pattern document data for a site search engine.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region or multi-region where the service is located (for example, 'global')
        collection_id: ID of the collection (for example, 'default_collection')
        data_store_id: ID of the DataStore (for example, 'example-datastore-id')
    """
    site_search_engine = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}/dataStores/{data_store_id}/siteSearchEngine"
    )

    request = discoveryengine_v1alpha.GetUriPatternDocumentDataRequest(
        site_search_engine=site_search_engine,
    )

    try:
        response = client.get_uri_pattern_document_data(request=request)
        print(f"Retrieved URI pattern document data: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get URI pattern document data for project={project_id} "
            f"location={location_id} collection={collection_id} data_store={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_sitesearchengineservice_uripatterndocumentdata_get]