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

# [START recommender_v1_recommender_mark_recommendation_claimed]
import sys

import google.api_core.exceptions
from google.cloud import recommender_v1

client = recommender_v1.RecommenderClient()


def mark_recommendation_claimed(
    project_id: str, location_id: str, recommender_id: str, recommendation_id: str
) -> None:
    """Marks a recommendation as claimed.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the recommendation, such as 'global' or a specific cloud region/zone.
        recommender_id: The identifier of the recommender, such as 'google.iam.policy.Recommender'.
        recommendation_id: The server-generated ID of the recommendation.
    """
    name = client.recommendation_path(
        project_id, location_id, recommender_id, recommendation_id
    )
    state_metadata = {"claimed_by": "example-user"}

    try:
        # Retrieve the latest recommendation state to obtain its fingerprint etag.
        recommendation = client.get_recommendation(name=name)
        etag = recommendation.etag

        response = client.mark_recommendation_claimed(
            name=name,
            etag=etag,
            state_metadata=state_metadata,
        )
        print(f"Claimed recommendation: {response.name}")
        print(f"Recommendation state: {response.state_info.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the recommendation exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Ensure the recommendation is in an active state and the etag is valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: MarkRecommendationClaimed request failed for recommendation "
            f"{recommendation_id} in recommender {recommender_id}, project {project_id}, "
            f"location {location_id}: {e}",
            file=sys.stderr,
        )
# [END recommender_v1_recommender_mark_recommendation_claimed]