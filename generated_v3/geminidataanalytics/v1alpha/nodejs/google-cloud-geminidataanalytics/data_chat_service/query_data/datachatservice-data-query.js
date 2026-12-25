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

// [START geminidataanalytics_v1alpha_datachatservice_query_data]

const {DataChatServiceClient} = require('@google-cloud/geminidataanalytics').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new DataChatServiceClient();

/**
 * Queries data using Gemini Data Analytics.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} datasetId - The BigQuery dataset ID containing the table to query.
 * @param {string} tableId - The BigQuery table ID to query.
 */
async function queryData(projectId, locationId, datasetId, tableId) {
  try {
    const prompt = 'What are the top 10 rows ordered by total revenue?';
    const parent = `projects/${projectId}/locations/${locationId}`;

    const tableReference = {
      projectId,
      datasetId,
      tableId,
    };
    const bqConfig = {
      tableReferences: [tableReference],
    };
    const context = {
      datasourceReferences: {
        bq: bqConfig,
      },
    };

    const request = {
      parent,
      prompt,
      context,
    };

    const [response] = await client.queryData(request);
    console.log('Query response received successfully:');
    console.log(response);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the BigQuery dataset and table exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: QueryData request failed for table ${tableId} in dataset ${datasetId}, project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END geminidataanalytics_v1alpha_datachatservice_query_data]

module.exports = { queryData };