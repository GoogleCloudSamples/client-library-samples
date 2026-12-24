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

// [START discoveryengine_v1beta_samplequeryservice_import_sample_queries]
'use strict';

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Use the importSampleQueries method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} sampleQuerySetId - ID of the SampleQuerySet (for example, 'example-samplequeryset-id')
 */
async function importSampleQueries(projectId, locationId, sampleQuerySetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}`;
    const inlineSource = {
      sampleQueries: [
        {
          queryEntry: {
            query: 'example search query',
          },
        },
      ],
    };

    const request = {
      parent,
      inlineSource,
    };

    // Initialize the long-running operation to import sample queries
    const [operation] = await client.importSampleQueries(request);
    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log('Sample queries imported successfully.');
    console.log(`Operation response: ${JSON.stringify(response)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error (status ${err.code}, projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    } else {
      console.error(`error: Failed to import sample queries (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { importSampleQueries };
// [END discoveryengine_v1beta_samplequeryservice_import_sample_queries]