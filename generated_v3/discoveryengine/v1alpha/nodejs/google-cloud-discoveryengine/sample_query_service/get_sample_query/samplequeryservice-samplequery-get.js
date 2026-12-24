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

// [START discoveryengine_v1alpha_samplequeryservice_samplequery_get]
'use strict';

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Retrieves a SampleQuery resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 * @param {string} sampleQuerySetId - ID of the parent SampleQuerySet (for example, 'example-sample-query-set-id').
 * @param {string} sampleQueryId - ID of the SampleQuery to retrieve (for example, 'example-sample-query-id').
 */
async function getSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId) {
  const name = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}/sampleQueries/${sampleQueryId}`;

  try {
    const request = {
      name,
    };

    const [response] = await client.getSampleQuery(request);

    console.log(`Retrieved sample query: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Sample query not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied for resource: ${name}`);
    } else {
      console.error(`Failed to retrieve sample query: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getSampleQuery };
// [END discoveryengine_v1alpha_samplequeryservice_samplequery_get]