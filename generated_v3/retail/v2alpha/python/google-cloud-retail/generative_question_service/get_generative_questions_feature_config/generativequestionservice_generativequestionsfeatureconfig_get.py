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

# [START retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.GenerativeQuestionServiceClient()


def get_generative_questions_feature_config(
    project_id: str, location_id: str, catalog_id: str
) -> None:
    """Use the get_generative_questions_feature_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        catalog_id: The Retail catalog ID (for example, 'default_catalog').
    """
    catalog = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = retail_v2alpha.GetGenerativeQuestionsFeatureConfigRequest(
        catalog=catalog,
    )

    try:
        response = client.get_generative_questions_feature_config(request=request)
        print(f"Retrieved generative questions feature configuration for: {response.catalog}")
        print(f"Feature enabled: {response.feature_enabled}")
        print(f"Minimum products: {response.minimum_products}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the catalog exists and the catalog ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            "Error: GetGenerativeQuestionsFeatureConfig request failed for catalog"
            f" {catalog_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2alpha_generativequestionservice_generativequestionsfeatureconfig_get]