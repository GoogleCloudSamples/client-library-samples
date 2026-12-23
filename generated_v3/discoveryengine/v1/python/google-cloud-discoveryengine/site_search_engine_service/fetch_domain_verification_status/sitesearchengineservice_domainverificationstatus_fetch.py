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

# [START discoveryengine_v1_sitesearchengineservice_fetch_domain_verification_status]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.SiteSearchEngineServiceClient()


def fetch_domain_verification_status(
    project_id: str, location_id: str, collection_id: str, data_store_id: str
) -> None:
    """Fetch the domain verification status for target sites in a site search engine.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the data store (for example, 'global' or 'us').
        collection_id: The ID of the Collection (for example, 'default_collection').
        data_store_id: The ID of the DataStore configured for site search.
    """
    site_search_engine = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}/dataStores/{data_store_id}/siteSearchEngine"
    )

    request = discoveryengine_v1.FetchDomainVerificationStatusRequest(
        site_search_engine=site_search_engine,
    )

    try:
        response = client.fetch_domain_verification_status(request=request)
        for target_site in response:
            print(f"Target site URI pattern: {target_site.provided_uri_pattern}")
            print(f"Target site details: {target_site}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: fetch_domain_verification_status failed for "
            f"project_id={project_id} location_id={location_id} "
            f"collection_id={collection_id} data_store_id={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_sitesearchengineservice_fetch_domain_verification_status]