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

# [START recommender_v1_recommender_insighttypeconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import recommender_v1


def get_insight_type_config(
    insight_type_id: str, location_id: str, project_id: str
) -> None:
    """Retrieves configuration details for an insight type.

    Args:
        insight_type_id: The ID of the insight type (for example,
          'google.compute.firewall.Insight').
        location_id: The Google Cloud location (for example, 'global' or
          'us-central1').
        project_id: The Google Cloud project ID.
    """
    client = recommender_v1.RecommenderClient()

    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/insightTypes/{insight_type_id}/config"
    )

    request = recommender_v1.GetInsightTypeConfigRequest(name=name)

    try:
        response = client.get_insight_type_config(request=request)
        print(f"Insight type configuration: {response.name}")
        print(f"ETag: {response.etag}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get insight type config for project_id={project_id}, "
            f"location={location_id}, insight_type_id={insight_type_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END recommender_v1_recommender_insighttypeconfig_get]