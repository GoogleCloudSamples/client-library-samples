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

# [START gkerecommender_v1_gkeinferencequickstart_fetch_benchmarking_data]
import sys

import google.api_core.exceptions
from google.cloud import gkerecommender_v1

client = gkerecommender_v1.GkeInferenceQuickstartClient()


def fetch_benchmarking_data() -> None:
    """Fetch benchmarking data for a specific model and model server."""
    model_server_info = gkerecommender_v1.ModelServerInfo(
        model="google/gemma-2-2b-it",
        model_server="vllm",
    )

    request = gkerecommender_v1.FetchBenchmarkingDataRequest(
        model_server_info=model_server_info,
    )

    try:
        response = client.fetch_benchmarking_data(request=request)
        print(f"Fetched benchmarking data: {response}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the model server configuration exists and the model name is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: FetchBenchmarkingData request failed for model {model_server_info.model}: {e}",
            file=sys.stderr,
        )
# [END gkerecommender_v1_gkeinferencequickstart_fetch_benchmarking_data]