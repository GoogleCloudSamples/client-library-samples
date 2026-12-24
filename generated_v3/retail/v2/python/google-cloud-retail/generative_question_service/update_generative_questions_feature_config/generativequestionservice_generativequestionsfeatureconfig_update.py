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

# [START retail_v2_generativequestionservice_generativequestionsfeatureconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2
from google.protobuf import field_mask_pb2

client = retail_v2.GenerativeQuestionServiceClient()


def update_generative_questions_feature_config(
    project_id: str, location_id: str, catalog_id: str
) -> None:
    """Updates the generative questions feature configuration for a catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (typically 'global').
        catalog_id: The ID of the Retail catalog to configure (typically 'default_catalog').
    """
    generative_questions_feature_config = (
        retail_v2.GenerativeQuestionsFeatureConfig(
            catalog=f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}",
            minimum_products=5,
        )
    )
    update_mask = field_mask_pb2.FieldMask(paths=["minimum_products"])

    try:
        response = client.update_generative_questions_feature_config(
            generative_questions_feature_config=generative_questions_feature_config,
            update_mask=update_mask,
        )
        print(f"Updated generative questions feature config: {response.catalog}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateGenerativeQuestionsFeatureConfig request failed for catalog {catalog_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_generativequestionservice_generativequestionsfeatureconfig_update]