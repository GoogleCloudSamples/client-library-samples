/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START recommender_v1_recommender_mark_recommendation_succeeded]

const {RecommenderClient} = require('@google-cloud/recommender');
const {status} = require('@grpc/grpc-js');

const client = new RecommenderClient();

/**
 * Use the markRecommendationSucceeded method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The GCP location ID, such as 'global' or a specific regional location.
 * @param {string} recommenderId - The recommender identifier (e.g., 'google.compute.instance.MachineTypeRecommender').
 * @param {string} recommendationId - The server-generated recommendation ID.
 */
async function markRecommendationSucceeded(projectId, locationId, recommenderId, recommendationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/recommenders/${recommenderId}/recommendations/${recommendationId}`;

    // Retrieve the recommendation to obtain its current etag
    const [recommendation] = await client.getRecommendation({name});
    const etag = recommendation.etag;
    const stateMetadata = {
      applied_by: 'automation_tool',
    };

    const request = {
      name,
      etag,
      stateMetadata,
    };

    const [response] = await client.markRecommendationSucceeded(request);
    console.log(`Marked recommendation succeeded: ${response.name}`);
    console.log(`State: ${response.stateInfo?.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Error: Check that the recommendation is in a valid state to be marked as succeeded: ${err.message}`);
    } else {
      console.error(
        `Error: MarkRecommendationSucceeded failed for recommendation ${recommendationId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END recommender_v1_recommender_mark_recommendation_succeeded]

module.exports = { markRecommendationSucceeded };