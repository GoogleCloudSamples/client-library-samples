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

# [START recommender_v1beta1_recommender_mark_recommendation_succeeded]
import sys

import google.api_core.exceptions
from google.cloud import recommender_v1beta1


def mark_recommendation_succeeded(
    project_id: str,
    location_id: str,
    recommender_id: str,
    recommendation_id: str,
    etag: str,
) -> None:
    """Marks a recommendation as succeeded.

    Args:
        project_id: The Google Cloud project ID hosting the recommendation.
        location_id: The Google Cloud location ID (for example, 'global').
        recommender_id: The recommender identifier.
        recommendation_id: The server-generated recommendation ID.
        etag: The recommendation fingerprint for optimistic concurrency control.
    """
    client = recommender_v1beta1.RecommenderClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"recommenders/{recommender_id}/recommendations/{recommendation_id}"
    )

    # Recommender API requires etag values to be enclosed in quotes.
    if not (etag.startswith('"') and etag.endswith('"')):
        etag = f'"{etag}"'

    try:
        response = client.mark_recommendation_succeeded(name=name, etag=etag)
        print(f"Marked recommendation as SUCCEEDED: {response.name}")
        print(f"State: {response.state_info.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the recommendation exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Verify that the etag matches the current version and the state transition is valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: MarkRecommendationSucceeded request failed for recommendation "
            f"{recommendation_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END recommender_v1beta1_recommender_mark_recommendation_succeeded]