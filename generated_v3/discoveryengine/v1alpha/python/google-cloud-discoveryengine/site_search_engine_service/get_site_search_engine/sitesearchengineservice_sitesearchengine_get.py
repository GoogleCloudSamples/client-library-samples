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

# [START discoveryengine_v1alpha_sitesearchengineservice_sitesearchengine_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SiteSearchEngineServiceClient()


def get_site_search_engine(
    project_id: str, location_id: str, data_store_id: str
) -> None:
    """Retrieves the site search engine for a data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        data_store_id: The ID of the DataStore.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dataStores/{data_store_id}/siteSearchEngine"
    )

    request = discoveryengine_v1alpha.GetSiteSearchEngineRequest(
        name=name,
    )

    try:
        response = client.get_site_search_engine(request=request)
        print(f"Retrieved site search engine: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get site search engine for "
            f"project_id={project_id}, location_id={location_id}, "
            f"data_store_id={data_store_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_sitesearchengineservice_sitesearchengine_get]