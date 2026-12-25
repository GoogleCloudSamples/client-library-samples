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

# [START discoveryengine_v1alpha_estimatebillingservice_estimate_data_size]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.EstimateBillingServiceClient()


def estimate_data_size(project_id: str, location_id: str) -> None:
    """Estimates the data size for website data sources.

    Args:
        project_id: The Google Cloud project identifier.
        location_id: The Google Cloud location ID (for example, 'global').
    """
    location = f"projects/{project_id}/locations/{location_id}"
    website_data_source = (
        discoveryengine_v1alpha.EstimateDataSizeRequest.WebsiteDataSource(
            estimator_uri_patterns=[
                discoveryengine_v1alpha.EstimateDataSizeRequest.WebsiteDataSource.EstimatorUriPattern(
                    provided_uri_pattern="https://cloud.google.com/*",
                    exact_match=False,
                    exclusive=False,
                )
            ]
        )
    )

    request = discoveryengine_v1alpha.EstimateDataSizeRequest(
        location=location,
        website_data_source=website_data_source,
    )

    try:
        operation = client.estimate_data_size(request=request)
        response = operation.result()
        print(f"Data size in bytes: {response.data_size_bytes}")
        print(f"Document count: {response.document_count}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the project and location exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: EstimateDataSize request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END discoveryengine_v1alpha_estimatebillingservice_estimate_data_size]