// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START cloudshell_v1_cloudshellservice_add_public_key]

import (
	"context"
	"fmt"
	"io"

	shell "cloud.google.com/go/shell/apiv1"
	shellpb "cloud.google.com/go/shell/apiv1/shellpb"
)

// addPublicKey adds a public SSH key to the specified Cloud Shell environment.
func addPublicKey(ctx context.Context, w io.Writer, userID string, environmentID string, key string) error {
	client, err := shell.NewCloudShellClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudShellClient: %w", err)
	}
	defer client.Close()

	environment := fmt.Sprintf("users/%s/environments/%s", userID, environmentID)
	req := &shellpb.AddPublicKeyRequest{
		Environment: environment,
		Key:         key,
	}

	op, err := client.AddPublicKey(ctx, req)
	if err != nil {
		return fmt.Errorf("adding public key to environment %q for user %q: %w", environmentID, userID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting to add public key to environment %q for user %q: %w", environmentID, userID, err)
	}

	fmt.Fprintf(w, "Added public key: %s\n", resp.GetKey())
	return nil
}

// [END cloudshell_v1_cloudshellservice_add_public_key]