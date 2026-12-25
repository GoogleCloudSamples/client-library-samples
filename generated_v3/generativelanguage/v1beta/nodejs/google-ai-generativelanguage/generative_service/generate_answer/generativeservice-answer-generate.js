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

// [START generativelanguage_v1beta_generativeservice_generate_answer]

const {GenerativeServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeServiceClient();

/**
 * Generates a grounded answer using the specified model and inline passages.
 *
 * @param {string} modelId - The identifier of the Model to use for generating the grounded answer.
 */
async function generateAnswer(modelId) {
  try {
    const answerStyle = 'ABSTRACTIVE';
    const model = `models/${modelId}`;
    const contents = [
      {
        parts: [{text: 'What is the speed of light in a vacuum?'}],
      },
    ];

    const inlinePassages = {
      passages: [
        {
          id: 'passage1',
          content: {
            parts: [
              {
                text: 'The speed of light in a vacuum is exactly 299,792,458 meters per second.',
              },
            ],
          },
        },
      ],
    };

    const request = {
      model,
      contents,
      answerStyle,
      inlinePassages,
    };

    const [response] = await client.generateAnswer(request);

    console.log(`Generated answer: ${response.answer?.parts?.[0]?.text}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GenerateAnswer request failed for model ${modelId}: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1beta_generativeservice_generate_answer]

module.exports = { generateAnswer };