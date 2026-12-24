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

// [START discoveryengine_v1beta_samplequeryservice_samplequery_create]
'use strict';

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1beta;

const client = new SampleQueryServiceClient();

/**
 * Use the createSampleQuery method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location for the Discovery Engine resources (for example, 'global').
 * @param {string} sampleQuerySetId - The ID of the existing parent SampleQuerySet (for example, 'example-query-set-123').
 * @param {string} sampleQueryId - Caller-chosen ID for the SampleQuery (for example, 'example-sample-query'). Must conform to RFC-1034 with a maximum length of 63 characters.
 */
async function createSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}`;
    const sampleQuery = {
      queryEntry: {
        query: 'cloud storage pricing',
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
    console.error(
      `error: Failed to create sample query (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { createSampleQuery };
// [END discoveryengine_v1beta_samplequeryservice_samplequery_create]