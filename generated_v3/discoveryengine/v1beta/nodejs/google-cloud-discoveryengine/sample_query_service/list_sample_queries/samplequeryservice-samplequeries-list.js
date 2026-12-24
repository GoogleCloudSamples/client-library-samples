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

// [START discoveryengine_v1beta_samplequeryservice_samplequeries_list]
'use strict';

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Lists sample queries in a sample query set.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud location where the sample query set is located (for example, 'global')
 * @param {string} sampleQuerySetId - The ID of the existing sample query set.
 */
async function listSampleQueries(projectId, locationId, sampleQuerySetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}`;
    const request = {
      parent,
    };

    const [sampleQueries] = await client.listSampleQueries(request);
    console.log(`Retrieved ${sampleQueries.length} sample queries:`);
    for (const sampleQuery of sampleQueries) {
      console.log(`- Name: ${sampleQuery.name}`);
      if (sampleQuery.queryEntry && sampleQuery.queryEntry.query) {
        console.log(`  Query: ${sampleQuery.queryEntry.query}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    } else {
      console.error(`error: failed to list sample queries (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listSampleQueries };
// [END discoveryengine_v1beta_samplequeryservice_samplequeries_list]