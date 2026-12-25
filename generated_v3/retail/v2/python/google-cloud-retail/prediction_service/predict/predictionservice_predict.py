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

# [START retail_v2_predictionservice_predict]
import sys

from google.api_core import exceptions
from google.cloud import retail_v2


def predict(
    serving_config_id: str, project_id: str, location_id: str, catalog_id: str
) -> None:
    """Generates recommendation predictions for a visitor.

    Args:
        serving_config_id: The ID of the Recommendations AI serving config (for
          example, 'recently_viewed_default').
        project_id: The Google Cloud project ID.
        location_id: The location ID for the Retail service (must be 'global').
        catalog_id: The Retail catalog ID (typically 'default_catalog').
    """
    client = retail_v2.PredictionServiceClient()

    placement = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/servingConfigs/{serving_config_id}"
    )
    user_event = retail_v2.UserEvent(
        event_type="home-page-view",
        visitor_id="example-visitor-id",
    )

    request = retail_v2.PredictRequest(
        placement=placement,
        user_event=user_event,
    )

    try:
        response = client.predict(request=request)
        print(f"Prediction results retrieved: {len(response.results)} items")
        for result in response.results:
            print(f"Product ID: {result.id}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: Predict request failed for serving config {serving_config_id}"
            f" in catalog {catalog_id}, location {location_id},"
            f" project {project_id}: {e}",
            file=sys.stderr,
        )


# [END retail_v2_predictionservice_predict]