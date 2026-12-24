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

// [START securesourcemanager_v1_securesourcemanager_instance_create]

import (
	"context"
	"errors"
	"fmt"
	"io"
	"time"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	"cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// createInstance provisions a new Secure Source Manager instance.
func createInstance(ctx context.Context, w io.Writer, instanceID string, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	instance := &securesourcemanagerpb.Instance{}

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.CreateInstanceRequest{
		Parent:     parent,
		InstanceId: instanceID,
		Instance:   instance,
	}

	op, err := client.CreateInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateInstance: %w", err)
	}

	waitCtx, cancel := context.WithTimeout(ctx, 15*time.Minute)
	defer cancel()

	resp, err := op.Wait(waitCtx)
	if err != nil {
		if errors.Is(err, context.DeadlineExceeded) {
			fmt.Fprintf(w, "Instance creation operation started: %s\n", op.Name())
			return nil
		}
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Created instance: %s\n", resp.GetName())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_instance_create]