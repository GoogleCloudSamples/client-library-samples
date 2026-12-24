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

# [START gkerecommender_v1_gkeinferencequickstart_generate_optimized_manifest]
import sys

import google.api_core.exceptions
from google.cloud import gkerecommender_v1


def generate_optimized_manifest() -> None:
    """Generates an optimized Kubernetes manifest for model inference on GKE."""
    client = gkerecommender_v1.GkeInferenceQuickstartClient()

    accelerator_type = "nvidia-l4"
    model_server_info = gkerecommender_v1.ModelServerInfo(
        model="google/gemma-2-9b-it",
        model_server="vllm",
    )

    try:
        profiles_response = client.fetch_profiles(
            request=gkerecommender_v1.FetchProfilesRequest()
        )
        selected_profile = next(
            (
                profile
                for profile in profiles_response.profile
                if profile.model_server_info.model
                and profile.model_server_info.model_server
                and profile.accelerator_type
            ),
            None,
        )
        if selected_profile is not None:
            accelerator_type = selected_profile.accelerator_type
            model_server_info = gkerecommender_v1.ModelServerInfo(
                model=selected_profile.model_server_info.model,
                model_server=selected_profile.model_server_info.model_server,
                model_server_version=selected_profile.model_server_info.model_server_version,
            )

        request = gkerecommender_v1.GenerateOptimizedManifestRequest(
            accelerator_type=accelerator_type,
            model_server_info=model_server_info,
        )
        response = client.generate_optimized_manifest(request=request)
        print("Generated optimized manifest successfully:")
        print(response)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: generate_optimized_manifest failed for model={model_server_info.model} accelerator_type={accelerator_type}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkerecommender_v1_gkeinferencequickstart_generate_optimized_manifest]