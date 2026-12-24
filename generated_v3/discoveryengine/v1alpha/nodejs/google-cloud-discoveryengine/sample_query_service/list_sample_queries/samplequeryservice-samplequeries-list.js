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

// [START discoveryengine_v1alpha_samplequeryservice_samplequeries_list]

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Lists sample queries in a sample query set.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} sampleQuerySetId - The ID of the sample query set.
 */
async function listSampleQueries(projectId, locationId, sampleQuerySetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}`;

    const [sampleQueries] = await client.listSampleQueries({parent});

    for (const sampleQuery of sampleQueries) {
      console.log(`Sample query: ${sampleQuery.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the authenticated identity has necessary permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSampleQueries request failed for sample query set ${sampleQuerySetId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END discoveryengine_v1alpha_samplequeryservice_samplequeries_list]

module.exports = { listSampleQueries };