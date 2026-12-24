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

# [START retail_v2_generativequestionservice_generativequestionsfeatureconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.GenerativeQuestionServiceClient()


def get_generative_questions_feature_config(
    project_id: str, location_id: str, catalog_id: str
) -> None:
    """Use the get_generative_questions_feature_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the catalog, typically 'global'.
        catalog_id: The ID of the Catalog, typically 'default_catalog'.
    """
    catalog = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    )

    request = retail_v2.GetGenerativeQuestionsFeatureConfigRequest(
        catalog=catalog,
    )

    try:
        response = client.get_generative_questions_feature_config(
            request=request
        )
        print(
            f"Generative questions feature config catalog: {response.catalog}"
        )
        print(f"Feature enabled: {response.feature_enabled}")
        print(f"Minimum products: {response.minimum_products}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the catalog exists and the catalog ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetGenerativeQuestionsFeatureConfig request failed for catalog {catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_generativequestionservice_generativequestionsfeatureconfig_get]