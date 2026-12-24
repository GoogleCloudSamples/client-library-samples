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

// [START sqladmin_v1_sqlinstancesservice_ephemeral_create]

import (
	"context"
	"crypto/rand"
	"crypto/rsa"
	"crypto/x509"
	"encoding/pem"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// createEphemeral generates an ephemeral SSL certificate for authenticating to a Cloud SQL instance.
func createEphemeral(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	privateKey, err := rsa.GenerateKey(rand.Reader, 2048)
	if err != nil {
		return fmt.Errorf("rsa.GenerateKey: %w", err)
	}
	pubASN1, err := x509.MarshalPKIXPublicKey(&privateKey.PublicKey)
	if err != nil {
		return fmt.Errorf("x509.MarshalPKIXPublicKey: %w", err)
	}
	pubPEM := pem.EncodeToMemory(&pem.Block{
		Type:  "PUBLIC KEY",
		Bytes: pubASN1,
	})

	// Ephemeral certificates require a PEM-encoded public key.
	body := &sqlpb.SslCertsCreateEphemeralRequest{
		PublicKey: string(pubPEM),
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesCreateEphemeralCertRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	cert, err := client.CreateEphemeral(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateEphemeral: %w", err)
	}

	fmt.Fprintf(w, "Created ephemeral certificate: %s\n", cert.GetCertSerialNumber())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_ephemeral_create]
