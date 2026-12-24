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

// [START discoveryengine_v1alpha_samplequeryservice_samplequery_create]

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Creates a sample query in the specified sample query set.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} sampleQuerySetId - The ID of the parent SampleQuerySet (for example, 'sample-query-set-123').
 * @param {string} sampleQueryId - The caller-chosen ID for the SampleQuery conforming to RFC-1034 (for example, 'sample-query-123').
 */
async function createSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}`;
    const sampleQuery = {
      queryEntry: {
        query: 'sample search query',
      },
    };

    const request = {
      parent,
      sampleQuery,
      sampleQueryId,
    };

    const [response] = await client.createSampleQuery(request);
    console.log(`Created sample query: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the sample query ID is unique within the sample query set: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent sample query set exists and the location is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: createSampleQuery failed for sample query ${sampleQueryId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END discoveryengine_v1alpha_samplequeryservice_samplequery_create]

module.exports = { createSampleQuery };