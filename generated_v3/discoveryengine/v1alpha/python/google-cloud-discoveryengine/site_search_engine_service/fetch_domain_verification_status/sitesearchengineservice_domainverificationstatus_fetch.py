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

# [START discoveryengine_v1alpha_sitesearchengineservice_fetch_domain_verification_status]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SiteSearchEngineServiceClient()


def fetch_domain_verification_status(
    project_id: str,
    location_id: str,
    collection_id: str,
    data_store_id: str,
) -> None:
    """Fetches domain verification status for a site search engine data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'global')
        collection_id: ID of the collection (for example, 'default_collection')
        data_store_id: ID of the data store (for example, 'example-datastore-id')
    """
    site_search_engine = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}/dataStores/{data_store_id}/siteSearchEngine"
    )

    request = discoveryengine_v1alpha.FetchDomainVerificationStatusRequest(
        site_search_engine=site_search_engine,
        page_size=10,
    )

    try:
        response = client.fetch_domain_verification_status(request=request)
        for target_site in response:
            print(f"Target site pattern: {target_site.provided_uri_pattern}")
            print(
                f"Verification state: {target_site.site_verification_info.site_verification_state}"
            )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: fetch_domain_verification_status failed for project_id={project_id} "
            f"location_id={location_id} collection_id={collection_id} data_store_id={data_store_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_sitesearchengineservice_fetch_domain_verification_status]